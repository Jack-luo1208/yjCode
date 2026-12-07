function f11082() {
  let responseURL;
  const obj = { statusText: closure_3.statusText, headers: null };
  const tmp = closure_3;
  const str = closure_3.getAllResponseHeaders() || "";
  const obj1 = Object.create(closure_2_5.prototype);
  closure_129_0 = undefined;
  obj1.map = {};
  if (undefined instanceof closure_2_5) {
    const item = undefined.forEach(function() { /* body not rendered: F10244 */ }, obj1);
  } else {
    const _Array = Array;
    if (Array.isArray(undefined)) {
      const item1 = undefined.forEach(() => { /* body not rendered: F10245 */ }, obj1);
    }
  }
  closure_130_0 = obj1;
  const str2 = str.replace(/\r?\n[\t ]+/g, " ");
  const parts = str2.split("\r");
  const mapped = parts.map(() => { /* body not rendered: F10255 */ });
  const item2 = mapped.forEach(function() { /* body not rendered: F10256 */ });
  obj.headers = obj1;
  closure_0 = obj;
  const url = closure_2.url;
  if (url.indexOf("file://") < 0) {
    obj.status = tmp.status;
  } else {
    obj.status = 200;
  }
  if ("responseURL" in tmp) {
    responseURL = tmp.responseURL;
  } else {
    const headers = obj.headers;
    responseURL = headers.get("X-Request-URL");
  }
  obj.url = responseURL;
  closure_1 = "response" in tmp ? tmp.response : tmp.responseText;
  const timerId = setTimeout(() => { /* body not rendered: F11259 */ }, 0);
}
