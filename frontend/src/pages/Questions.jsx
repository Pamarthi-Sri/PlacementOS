import { useState } from "react";
import "./Questions.css";

export default function Questions() {

    const [questions] = useState([
        { id: 1, question: "What is Java?" },
        { id: 2, question: "Difference between Array and ArrayList?" },
        { id: 3, question: "What is OOP?" },
        { id: 4, question: "What is React?" },
        { id: 5, question: "What is DBMS?" },
        { id: 6, question: "What is SQL?" },
        { id: 7, question: "Difference between GET and POST?" },
        { id: 8, question: "What is Spring Boot?" }
    ]);

    return (
        <div className="questions-container">

            <h1>Interview Questions</h1>

            <h3>Total Questions: {questions.length}</h3>

            {questions.map((q) => (
                <div
                    key={q.id}
                    className="question-card"
                >
                    <h3>{q.question}</h3>
                </div>
            ))}

        </div>
    );
}