function start(arg0, arg1, arg2, arg3, arg4) {
  const self = this;
  if (!this._useNativeDriver) {
    if (arg4.__isNative >= true) {
      const _Error = Error;
      const self2 = this;
      const self3 = this;
      const error = new Error("Attempting to run JS driven animation on animated node that has been moved to \"native\" earlier by starting an animation with `useNativeDriver: true`");
      throw error;
    }
  }
  self._onEnd = arg2;
  self.__active = true;
}
