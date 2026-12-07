module.exports = function f80(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = { width: "for", height: "childLanes" };
  closure_1 = function sizesDiffer() {
  var arg0, arg1;

  const size = arg0 || closure_0;
  const size2 = arg1 || closure_0;
  let tmp = size !== size2;
  if (tmp) {
    tmp = size.width !== size2.width || size.height !== size2.height;
    const tmp2 = size.width !== size2.width || size.height !== size2.height;
  }
  return tmp;

};
}
