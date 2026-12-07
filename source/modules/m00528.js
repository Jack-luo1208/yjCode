module.exports = function f530(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function oneArgumentPooler() { /* body not rendered: F4539 */ }
  closure_1 = function standardReleaser() {
  var arg0;

  const self = this;
  closure_0.default(arg0 instanceof self, "Trying to release an instance into a pool of a different type.");
  arg0.destructor();
  if (self.instancePool.length < self.poolSize) {
    const instancePool = self.instancePool;
    instancePool.push(arg0);
  }

};
  closure_2 = 10;
  closure_3 = oneArgumentPooler;
  closure_4 = { addPoolingTo() {
  var arg0, arg1;

  let tmp = arg1;
  arg0.instancePool = [];
  if (!arg1) {
    tmp = closure_3;
  }
  arg0.getPooled = tmp;
  if (!arg0.poolSize) {
    arg0.poolSize = closure_2;
  }
  arg0.release = closure_1;
  return arg0;

}, oneArgumentPooler, twoArgumentPooler() { /* body not rendered: F4540 */ }, threeArgumentPooler() { /* body not rendered: F4541 */ }, fourArgumentPooler() { /* body not rendered: F4542 */ } };
}
