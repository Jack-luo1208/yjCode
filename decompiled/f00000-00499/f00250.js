function f250(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F3021 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.createMutationRecord = function createMutationRecord() { /* body not rendered: F3020 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F3022 */ } };
  Object.defineProperty(exports, "MutationRecord_public", obj1);
  closure_0 = require(dependencyMap[0]);
  class MutationRecord {
    constructor(arg0) {
      obj = Object.create(new.target.prototype);
      obj._target = global.target;
      obj._addedNodes = closure_1_0.createNodeList(global.addedNodes);
      obj._removedNodes = closure_1_0.createNodeList(global.removedNodes);
      return obj;
    }
  }
  const prototype = MutationRecord.prototype;
  const _module = require(dependencyMap[1]);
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
