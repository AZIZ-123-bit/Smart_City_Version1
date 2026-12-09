async function showEvents() {
  var word = document.getElementById("search").value;
  var events = await call("GET", "/api/events?q=" + encodeURIComponent(word));
  var html = "";
  for (var i = 0; i < events.length; i++) {
    var e = events[i];
    html += '<div class="card"><span class="type">' + esc(e.sport) + "</span><h3>" + esc(e.title) + "</h3>" +
      "<p>" + esc(e.date) + " - " + esc(e.venue) + '</p><p class="small">' + e.left + " of " + e.capacity + " tickets left</p>";
    if (e.left > 0) {
      html += '<select id="qty-' + e._id + '"><option>1</option><option>2</option><option>3</option><option>4</option><option>5</option><option>6</option></select>' +
        '<button onclick="reserve(\'' + e._id + '\')">Reserve</button> ';
    } else {
      html += "<p>Sold out</p>";
    }
    if (user && user.role === "ADMIN") {
      html += '<button class="red" onclick="removeEvent(\'' + e._id + '\')">Delete</button>';
    }
    html += "</div>";
  }
  if (events.length === 0) {
    html = '<p class="empty">Nothing found.</p>';
  }
  document.getElementById("list").innerHTML = html;
}
async function reserve(id) {
  if (!user) {
    window.location = "login.html";
    return;
  }
  try {
    var answer = await call("POST", "/api/events/" + id + "/book", { quantity: document.getElementById("qty-" + id).value });
    showMessage("Reserved! Your code is " + answer.code, "ok");
  } catch (error) {
    showMessage(error.message, "error");
  }
  showEvents();
}
async function removeEvent(id) {
  await call("DELETE", "/api/events/" + id);
  showEvents();
}
async function init() {
  await start();
  showEvents();
}
init();
