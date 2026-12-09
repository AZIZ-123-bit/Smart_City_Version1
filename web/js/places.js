async function showPlaces() {
  var word = document.getElementById("search").value;
  var box = document.getElementById("type");
  var type = (box && box.value) || TYPES;
  var places = await call("GET", "/api/places?type=" + type + "&q=" + encodeURIComponent(word));
  var html = "";
  for (var i = 0; i < places.length; i++) {
    var p = places[i];
    html += '<div class="card"><span class="type">' + esc(p.type) + "</span><h3>" + esc(p.name) + "</h3><p>" + esc(p.description) +
      '</p><p class="small">' + esc(p.summary) + "<br>" + esc(p.address) + "</p>";
    if (user && user.role === "ADMIN") {
      html += '<button class="red" onclick="removePlace(\'' + p._id + '\')">Delete</button>';
    }
    html += "</div>";
  }
  if (places.length === 0) {
    html = '<p class="empty">Nothing found.</p>';
  }
  document.getElementById("list").innerHTML = html;
}
async function removePlace(id) {
  await call("DELETE", "/api/places/" + id);
  showPlaces();
}
function makeTypeList() {
  if (!document.getElementById("type")) {
    return;
  }
  var types = TYPES.split(",");
  var html = '<option value="">All types</option>';
  for (var i = 0; i < types.length; i++) {
    html += '<option value="' + types[i] + '">' + types[i] + "</option>";
  }
  document.getElementById("type").innerHTML = html;
  if (types.length === 1) {
    document.getElementById("type").style.display = "none";
  }
}
async function init() {
  await start();
  makeTypeList();
  showPlaces();
}
init();
