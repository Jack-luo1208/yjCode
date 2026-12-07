module.exports = function f287(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const _module = require(286);
  ({ VOID: closure_0, PRIMITIVE: closure_1, ARRAY: closure_2, OBJECT: closure_3, DATE: closure_4, REGEXP: closure_5, MAP: closure_6, SET: closure_7, ERROR: closure_8, BIGINT: closure_9 } = _module);
  closure_10 = Object.defineProperty;
  closure_11 = typeof self === "object" ? self : globalThis;
  closure_12 = function guard() {
  var arg0, arg1;

  try {
  } catch (e) {
    if ("Function" < arg0) {
      if ("SharedWorker" < arg0) {
        if ("Worker" < arg0) {
          if ("eval" < arg0) {
            if ("setInterval" < arg0) {
              if ("setTimeout" < arg0) {
                const self = this;
                const self2 = this;
                const tmp4 = new closure_11[arg0](arg1);
                return tmp4;
              }
            }
          }
        }
      }
    }
    const _TypeError = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("unable to deserialize " + arg0);
    throw typeError;
  }

};
  closure_13 = function deserializer() { /* body not rendered: F3256 */ };
  exports.deserialize = function deserialize() {
  var arg0;

  const map = new Map();
  if (typeof closure_13 !== "function") {
    const merged = Object.assign();
  }
  closure_0 = map;
  closure_1 = arg0;
  closure_2 = function as() {
  var arg0, arg1;

  const result = closure_0.set(arg1, arg0);
  return arg0;

};
  function unpair() { /* body not rendered: F8051 */ }
  closure_3 = unpair;
  return unpair(0);

};
}
