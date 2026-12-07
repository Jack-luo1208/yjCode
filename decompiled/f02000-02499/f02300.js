function FiberRootNode(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8) {
  const self = this;
  this.tag = arg1;
  this.containerInfo = arg0;
  this.pendingChildren = null;
  this.current = null;
  this.pingCache = null;
  this.timeoutHandle = -1;
  this.cancelPendingCommit = null;
  this.context = null;
  this.pendingContext = null;
  this.next = null;
  this.callbackNode = null;
  this.callbackPriority = 0;
  const items = [];
  let num = 0;
  do {
    let arr1 = items.push(-1);
    num = num + 1;
  } while (num < 31);
  self.expirationTimes = items;
  self.pendingLanes = 0;
  self.suspendedLanes = 0;
  self.pingedLanes = 0;
  self.warmLanes = 0;
  self.expiredLanes = 0;
  self.errorRecoveryDisabledLanes = 0;
  self.shellSuspendCounter = 0;
  self.entangledLanes = 0;
  const items1 = [];
  let num2 = 0;
  do {
    let arr4 = items1.push(0);
    num2 = num2 + 1;
  } while (num2 < 31);
  self.entanglements = items1;
  const items2 = [];
  let num3 = 0;
  do {
    let arr5 = items2.push(null);
    num3 = num3 + 1;
  } while (num3 < 31);
  self.hiddenUpdates = items2;
  self.identifierPrefix = arg3;
  self.onUncaughtError = arg4;
  self.onCaughtError = arg5;
  self.onRecoverableError = arg6;
  self.pooledCache = null;
  self.pooledCacheLanes = 0;
  self.formState = arg8;
  self.transitionTypes = null;
  self.incompleteTransitions = new Map();
  const map = new Map();
}
