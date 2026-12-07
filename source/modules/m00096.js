module.exports = function f98(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = { x: "for", y: "childLanes" };
  closure_1 = function pointsDiffer() {
  var arg0, arg1;

  const point = arg0 || closure_0;
  const point2 = arg1 || closure_0;
  let tmp = point !== point2;
  if (tmp) {
    tmp = point.x !== point2.x || point.y !== point2.y;
    const tmp2 = point.x !== point2.x || point.y !== point2.y;
  }
  return tmp;

};
}
