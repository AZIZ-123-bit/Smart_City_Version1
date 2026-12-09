async function login() {
  try {
    var answer = await call("POST", "/api/login", {
      email: document.getElementById("login-email").value,
      password: document.getElementById("login-password").value
    });
    localStorage.setItem("token", answer.token);
    window.location = "index.html";
  } catch (error) {
    showMessage(error.message, "error");
  }
}
async function register() {
  try {
    await call("POST", "/api/register", {
      fullName: document.getElementById("reg-name").value,
      email: document.getElementById("reg-email").value,
      password: document.getElementById("reg-password").value
    });
    showMessage("Account created. You can sign in now.", "ok");
  } catch (error) {
    showMessage(error.message, "error");
  }
}
start();
