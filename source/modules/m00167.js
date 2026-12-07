module.exports = function f169(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function queueMicrotask() {
  var arg0;

  if (arguments.length < 1) {
    const _TypeError2 = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError = new TypeError("queueMicrotask must be called with at least one argument (a function to call)");
    throw typeError;
  } else if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("The argument to queueMicrotask must be a function.");
    throw typeError1;
  } else {
    let promise = closure_0;
    if (!promise) {
      const resolved = Promise.resolve();
      closure_0 = resolved;
      promise = resolved;
    }
    const nextPromise = promise.then(arg0);
    nextPromise.catch(() => { /* body not rendered: F7873 */ });
  }

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
}
