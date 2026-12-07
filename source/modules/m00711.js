module.exports = function f713(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function markActionEnqueuedAndReturnId() {

  try {
  } catch (e) {
    const sum = closure_1 + 1;
    closure_1 = sum;
    const obj = { actionId: null };
    obj.actionId = sum;
    closure_0.mark("expo-router:action-enqueued", obj);
    return sum;
  }

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "markActionEnqueuedAndReturnId", obj);
  closure_0 = require(712);
  closure_1 = 0;
}
