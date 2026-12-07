function LegacyEventEmitter(arg0) {
  const merged = Object.assign({ _listenerCount: 0 });
  if (arg0.__expo_module_name__) {
    return arg0;
  } else {
    merged._nativeModule = arg0;
    const self = this;
    const self2 = this;
    const nativeEventEmitter = new closure_1_1.NativeEventEmitter(arg0);
    merged._eventEmitter = nativeEventEmitter;
    return merged;
  }
}
