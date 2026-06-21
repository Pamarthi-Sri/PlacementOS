import { useEffect, useState } from "react";
import "./Skills.css";

export default function Skills() {

    const [skills, setSkills] = useState([]);
    const [skillName, setSkillName] = useState("");

    useEffect(() => {
        getSkills();
    }, []);

    const getSkills = async () => {
        const response = await fetch("http://localhost:8080/skills");
        const data = await response.json();
        setSkills(data);
    };

    const addSkill = async () => {

        if (skillName.trim() === "") {
            alert("Please enter a skill");
            return;
        }

        await fetch("http://localhost:8080/skills", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                skillName
            })
        });

        setSkillName("");
        getSkills();
    };

    const deleteSkill = async (id) => {

        await fetch(`http://localhost:8080/skills/${id}`, {
            method: "DELETE"
        });

        getSkills();
    };

    return (
        <div className="skills-container">

            <h1>Skills</h1>

            <h3>Total Skills: {skills.length}</h3>

            <input
                className="skill-input"
                type="text"
                placeholder="Enter Skill"
                value={skillName}
                onChange={(e) => setSkillName(e.target.value)}
            />

            <button
                className="add-btn"
                onClick={addSkill}
            >
                Add Skill
            </button>

            <hr />

            {skills.map((skill) => (
                <div
                    key={skill.id}
                    className="skill-card"
                >
                    <h3>{skill.skillName}</h3>

                    <button
                        className="delete-btn"
                        onClick={() => deleteSkill(skill.id)}
                    >
                        Delete
                    </button>

                </div>
            ))}

        </div>
    );
}