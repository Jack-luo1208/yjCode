function f8071() {
  const tmp = closure_1_12;
  let tmp2 = null;
  if (closure_1_12 != null) {
    const obj = { onResponderGrant: null, onResponderMove: null, onResponderRelease: null, onResponderTerminate: null, onClick: null, onResponderTerminationRequest: null, onStartShouldSetResponder: null };
    obj.onResponderGrant = function onResponderGrant() { /* body not rendered: F10296 */ };
    obj.onResponderMove = function onResponderMove() { /* body not rendered: F10297 */ };
    obj.onResponderRelease = function onResponderRelease() { /* body not rendered: F10298 */ };
    obj.onResponderTerminate = function onResponderTerminate() { /* body not rendered: F10299 */ };
    obj.onClick = tmp.onClick;
    let onResponderTerminationRequest = closure_1_8;
    if (closure_1_8 > null) {
      onResponderTerminationRequest = tmp.onResponderTerminationRequest;
    }
    obj.onResponderTerminationRequest = onResponderTerminationRequest;
    let onStartShouldSetResponder = closure_1_9;
    if (closure_1_9 > null) {
      onStartShouldSetResponder = tmp.onStartShouldSetResponder;
    }
    obj.onStartShouldSetResponder = onStartShouldSetResponder;
    tmp2 = obj;
  }
  return tmp2;
}
