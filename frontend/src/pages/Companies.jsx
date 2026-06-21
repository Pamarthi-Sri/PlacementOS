import { useEffect, useState } from "react";
import "./Companies.css";

export default function Companies() {

    const [companies, setCompanies] = useState([]);
    const [companyName, setCompanyName] = useState("");
    const [status, setStatus] = useState("");

    const getCompanies = () => {
        fetch("http://localhost:8080/companies")
            .then((res) => res.json())
            .then((data) => setCompanies(data))
            .catch((err) => console.log(err));
    };

    useEffect(() => {
        getCompanies();
    }, []);

    const addCompany = () => {

        if (!companyName || !status) {
            alert("Please fill all fields");
            return;
        }

        const company = {
            companyName,
            status
        };

        fetch("http://localhost:8080/companies", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(company)
        })
            .then((res) => res.text())
            .then(() => {
                getCompanies();
                setCompanyName("");
                setStatus("");
            })
            .catch((err) => console.log(err));
    };

    const deleteCompany = async (id) => {
        await fetch(`http://localhost:8080/companies/${id}`, {
            method: "DELETE"
        });

        getCompanies();
    };

    return (
        <div className="companies-container">

            <h1>🏢 Companies</h1>

            <h3>Total Companies: {companies.length}</h3>

            <div className="form-section">

                <input
                    type="text"
                    placeholder="Company Name"
                    value={companyName}
                    onChange={(e) => setCompanyName(e.target.value)}
                />

                <select
                    value={status}
                    onChange={(e) => setStatus(e.target.value)}
                >
                    <option value="">Select Status</option>
                    <option value="Applied">Applied</option>
                    <option value="Interview">Interview</option>
                    <option value="Selected">Selected</option>
                    <option value="Rejected">Rejected</option>
                </select>

                <button onClick={addCompany}>
                    Add Company
                </button>

            </div>

            {companies.map((company) => (
                <div
                    key={company.id}
                    className="company-card"
                >
                    <h3>{company.companyName}</h3>

                    <p
                        style={{
                            fontWeight: "bold",
                            color:
                                company.status === "Selected"
                                    ? "green"
                                    : company.status === "Rejected"
                                    ? "red"
                                    : company.status === "Interview"
                                    ? "blue"
                                    : "orange"
                        }}
                    >
                        Status: {company.status}
                    </p>

                    <button
                        className="delete-btn"
                        onClick={() => deleteCompany(company.id)}
                    >
                        Delete
                    </button>
                </div>
            ))}
        </div>
    );
}