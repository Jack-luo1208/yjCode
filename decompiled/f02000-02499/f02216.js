function commitClassCallbacks(arg0) {
  const updateQueue = arg0.updateQueue;
  if (null < updateQueue) {
    closure_1_184(updateQueue, arg0.stateNode);
  }
}
