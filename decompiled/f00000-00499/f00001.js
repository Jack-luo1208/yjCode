function f1(arg0) {
  let fn;
  if (typeof globalThis.expo === "undefined") {
    fn = require;
  } else {
    fn = function() { /* body not rendered: F1213 */ };
  }
  arg0.$$require_external = fn;
}
