import { useState } from "react";
import axios from "axios";

function App() {
  const [data, setData] = useState({
    username: "",
    password: ""
  });

  const login = async () => {
    const res = await axios.post(
      "http://localhost:9090/login",
      data
    );

    localStorage.setItem("token", res.data);

    alert("Login Successful");
  };

  return (
    <div>
      <h2>JWT Login</h2>

      <input
        placeholder="Username"
        onChange={(e)=>
          setData({...data, username:e.target.value})
        }
      />

      <input
        type="password"
        placeholder="Password"
        onChange={(e)=>
          setData({...data, password:e.target.value})
        }
      />

      <button onClick={login}>Login</button>
    </div>
  );
}

export default App;