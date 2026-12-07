function AnimatedNode(arg0) {
  const merged = Object.assign({ _platformConfig: "params", __isNative: "params", __nativeTag: "type", __disableBatchingForNativeCreate: "childLanes", __isNativeValueNode: null, __updateSubscription: 0, __debugID: 0 });
  merged._listeners = new Map();
  let prop;
  const map = new Map();
  if (arg0 != null) {
    prop = arg0.unstable_disableBatchingForNativeCreate;
  }
  merged.__disableBatchingForNativeCreate = prop;
  return merged;
}
