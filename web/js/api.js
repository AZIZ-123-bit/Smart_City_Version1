var user = null;
function esc(text) {
  return String(text).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;").replace(/"/g, "&quot;");
}
async function call(method, url, body) {
  var options = { method: method, headers: {} };
  var token = localStorage.getItem("token");
  if (token) {
    options.headers["Authorization"] = "Bearer " + token;
  }
  if (body) {
    options.headers["Content-Type"] = "application/json";
    options.body = JSON.stringify(body);
  }
  var response = await fetch(url, options);
  var data = await response.json();
  if (!response.ok) {
    throw new Error(data.message);
  }
  return data;
}
function showMessage(text, kind) {
  var box = document.getElementById("message");
  box.className = "message " + kind;
  box.textContent = text;
}
function menu(links) {
  var page = location.pathname.split("/").pop() || "index.html";
  var html = "";
  for (var i = 0; i < links.length; i++) {
    var active = links[i][0] === page ? ' class="active"' : "";
    html += '<a href="' + links[i][0] + '"' + active + ">" + icon(links[i][1], 18) + links[i][2] + "</a>";
  }
  return html;
}
async function start() {
  try {
    var answer = await call("GET", "/api/me");
    user = answer.user;
  } catch (error) {
    user = null;
  }
  var explore = [["index.html", "home", "Home"], ["tourism.html", "tourism", "Tourism"], ["student.html", "education", "Student"],
    ["sport.html", "venues", "Sport events"], ["jobs.html", "jobs", "Jobs"], ["business.html", "businesses", "Business"]];
  var account = [];
  if (user) {
    account.push(["mytickets.html", "ticket", "My tickets"]);
  }
  if (user && user.role === "ADMIN") {
    account.push(["admin.html", "settings", "Administration"]);
  }
  var side = '<img class="logo" src="assets/cardiff-met-logo-white.png" alt="Cardiff Metropolitan University">' +
    '<div class="brand"><span>' + icon("building", 18) + '</span>SmartCity</div><div class="tagline">Your city, in one place</div>' +
    '<div class="label">EXPLORE</div>' + menu(explore);
  if (account.length > 0) {
    side += '<div class="label">MY ACCOUNT</div>' + menu(account);
  }
  document.getElementById("side").innerHTML = side;
  if (user) {
    document.getElementById("top").innerHTML = "<span>Hello, " + esc(user.fullName) + '</span><a class="btn" href="#" onclick="signOut()">Sign out</a>';
  } else {
    document.getElementById("top").innerHTML = '<a class="link" href="login.html">Sign in</a><a class="btn" href="login.html">Create account</a>';
  }
  var marks = document.querySelectorAll("[data-i]");
  for (var k = 0; k < marks.length; k++) {
    marks[k].innerHTML = icon(marks[k].getAttribute("data-i"), 26);
  }
  document.getElementById("foot").innerHTML = '<img src="assets/cardiff-met-logo-navy.png" alt="Cardiff Metropolitan University"><span>© 2026 SmartCity. All rights reserved.</span>';
}
async function signOut() {
  await call("POST", "/api/logout");
  localStorage.removeItem("token");
  window.location = "index.html";
}
