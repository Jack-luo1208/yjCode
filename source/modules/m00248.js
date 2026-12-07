module.exports = function f250(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createMutationRecord = function createMutationRecord() {
  var arg0;

  const tmp = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  obj._target = arg0.target;
  obj._addedNodes = closure_0.createNodeList(arg0.addedNodes);
  obj._removedNodes = closure_0.createNodeList(arg0.removedNodes);
  return obj;

};
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "MutationRecord_public", obj1);
  closure_0 = require(16);
  class MutationRecord {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      obj._target = global.target;
      obj._addedNodes = closure_1_0.createNodeList(global.addedNodes);
      obj._removedNodes = closure_1_0.createNodeList(global.removedNodes);
      return obj;
    }
  }
  const prototype = MutationRecord.prototype;
  const _module = require(11);
  Object.defineProperty(prototype, "addedNodes", { get: function addedNodes() { /* body not rendered: F3024 */ }, set: undefined });
  Object.defineProperty(prototype, "attributeName", { get: function attributeName() { /* body not rendered: F3025 */ }, set: undefined });
  Object.defineProperty(prototype, "nextSibling", { get: function nextSibling() { /* body not rendered: F3026 */ }, set: undefined });
  Object.defineProperty(prototype, "oldValue", { get: function oldValue() { /* body not rendered: F3027 */ }, set: undefined });
  Object.defineProperty(prototype, "previousSibling", { get: function previousSibling() { /* body not rendered: F3028 */ }, set: undefined });
  Object.defineProperty(prototype, "removedNodes", { get: function removedNodes() { /* body not rendered: F3029 */ }, set: undefined });
  Object.defineProperty(prototype, "target", { get: function target() { /* body not rendered: F3030 */ }, set: undefined });
  Object.defineProperty(prototype, "type", { get: function type() { /* body not rendered: F3031 */ }, set: undefined });
  closure_1 = MutationRecord;
  _module.setPlatformObject(MutationRecord);
  closure_2 = tmp5;
  tmp5.prototype = MutationRecord.prototype;
}
