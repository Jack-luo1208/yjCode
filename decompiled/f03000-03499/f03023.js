function MutationRecord(arg0) {
  const obj = Object.create(new.target.prototype);
  obj._target = arg0.target;
  obj._addedNodes = closure_1_0.createNodeList(arg0.addedNodes);
  obj._removedNodes = closure_1_0.createNodeList(arg0.removedNodes);
  return obj;
}
