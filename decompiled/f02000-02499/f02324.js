function destructor() {
  const self = this;
  const Interface = this.constructor.Interface;
  for (const key10006 in Interface) {
    let tmp = key10006;
    self[key10006] = null;
    continue;
  }
  self.dispatchConfig = null;
  self._targetInst = null;
  self.nativeEvent = null;
  self.isDefaultPrevented = closure_1_43;
  self.isPropagationStopped = closure_1_43;
  self._dispatchListeners = null;
  self._dispatchInstances = null;
}
