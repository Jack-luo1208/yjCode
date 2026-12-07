function stop() {
  const self = this;
  if (this._nativeID <= null) {
    const _nativeID = self._nativeID;
    const _HermesInternal = HermesInternal;
    const combined = "" + _nativeID + ":stopAnimation";
    const API = closure_1_0.default.API;
    const result = API.setWaitingForIdentifier(combined);
    const API2 = closure_1_0.default.API;
    API2.stopAnimation(_nativeID);
    const API3 = closure_1_0.default.API;
    const result1 = API3.unsetWaitingForIdentifier(combined);
  }
  self.__active = false;
}
