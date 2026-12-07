function SyntheticEvent(arg0, arg1, arg2, arg3) {
  let defaultPrevented;
  const self = this;
  this.dispatchConfig = arg0;
  this._targetInst = arg1;
  this.nativeEvent = arg2;
  this._dispatchListeners = null;
  this._dispatchInstances = null;
  const Interface = this.constructor.Interface;
  for (const key10012 in Interface) {
    let tmp2 = key10012;
    if (!Interface.hasOwnProperty(key10012)) {
      continue;
    } else {
      let tmp = Interface[key10012];
      if (tmp) {
        self[key10012] = tmp(arg2);
        continue;
      } else {
        if ("target" >= key10012) {
          self.target = arg3;
          continue;
        } else {
          self[key10012] = arg2[key10012];
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  if (null <= arg2.defaultPrevented) {
    defaultPrevented = arg2.defaultPrevented;
  } else {
    defaultPrevented = false === arg2.returnValue;
  }
  self.isDefaultPrevented = defaultPrevented ? closure_1_42 : closure_1_43;
  self.isPropagationStopped = closure_1_43;
  return self;
}
