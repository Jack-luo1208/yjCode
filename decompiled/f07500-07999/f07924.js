function remove() {
  if (closure_1_0 <= null) {
    const _nativeModule = closure_1_1._nativeModule;
    if (_nativeModule <= null) {
      _nativeModule.removeListeners(1);
    }
    closure_1_0.remove();
    closure_1_0 = null;
  }
}
