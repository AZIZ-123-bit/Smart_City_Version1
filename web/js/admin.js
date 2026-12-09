async function sendForm(url, fields) {
  var data = {};
  for (var i = 0; i < fields.length; i++) {
    data[fields[i]] = document.getElementById(url + "-" + fields[i]).value;
  }
  try {
    await call("POST", "/api/" + url, data);
    showMessage("Added.", "ok");
  } catch (error) {
    showMessage(error.message, "error");
  }
}
async function showUsers() {
  var users = await call("GET", "/api/users");
  var html = "<tr><th>Name</th><th>E-mail</th><th>Role</th><th></th></tr>";
  for (var i = 0; i < users.length; i++) {
    var u = users[i];
    html += "<tr><td>" + esc(u.fullName) + "</td><td>" + esc(u.email) + "</td><td>" + esc(u.role) + "</td><td>";
    if (u.role !== "ADMIN") {
      html += '<button class="red" onclick="removeUser(\'' + u._id + '\')">Delete</button>';
    }
    html += "</td></tr>";
  }
  document.getElementById("users").innerHTML = html;
}
async function removeUser(id) {
  await call("DELETE", "/api/users/" + id);
  showUsers();
}
async function init() {
  await start();
  if (!user || user.role !== "ADMIN") {
    document.getElementById("content").innerHTML = '<p class="empty">Administrators only.</p>';
    return;
  }
  showUsers();
}
init();
