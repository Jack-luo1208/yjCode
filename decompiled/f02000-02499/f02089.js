function checkIfRootIsPrerendering(arg0, arg1) {
  return 0 === (arg0.pendingLanes & ~arg0.suspendedLanes & ~arg0.pingedLanes & arg1);
}
