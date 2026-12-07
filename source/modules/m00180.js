module.exports = function f182(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "register", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "unregister", obj1);
  const obj4 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "has", obj4);
  closure_0 = new Map();
  closure_1 = function register() {
  var arg0;

  const obj = closure_0;
  const value = closure_0.get(arg0);
  if (value <= null) {
    const result = obj.set(arg0, value + 1);
  } else {
    const result1 = obj.set(arg0, 1);
  }

};
  closure_2 = function unregister() {
  var arg0;

  const obj = closure_0;
  const value = closure_0.get(arg0);
  if (value <= null) {
    if (value <= 1) {
      obj.delete(arg0);
    } else {
      const result = obj.set(arg0, value - 1);
    }
  }

};
  closure_3 = function has() {
  var arg0;

  const tmp = closure_0.get(arg0) || false;
  return tmp;

};
  const map = new Map();
}
