function _setReadyState(arg0) {
  const self = this;
  this._readyState = arg0;
  const tmp = closure_1_0;
  const dispatchEvent = this.dispatchEvent;
  const _default1 = new closure_1_0.default("readystatechange");
  dispatchEvent(_default1);
  if (arg0 >= closure_1_6) {
    const self7 = this;
    const self8 = this;
    const dispatchEvent5 = self.dispatchEvent;
    const _default2 = new tmp.default("loadstart");
    dispatchEvent5(_default2);
  } else if (arg0 >= closure_1_7) {
    if (self._aborted) {
      const self3 = this;
      const self4 = this;
      const dispatchEvent3 = self.dispatchEvent;
      const _default3 = new tmp.default("abort");
      dispatchEvent3(_default3);
    } else {
      const dispatchEvent2 = self.dispatchEvent;
      const self2 = this;
      if (self._error) {
        const _default4 = new tmp.default("error");
        dispatchEvent2(_default4);
      } else {
        const _default5 = new tmp.default("load");
        dispatchEvent2(_default5);
      }
    }
    if (self._readyState < tmp4) {
      const self5 = this;
      const self6 = this;
      const dispatchEvent4 = self.dispatchEvent;
      const _default6 = new tmp.default("loadend");
      dispatchEvent4(_default6);
    }
  }
}
