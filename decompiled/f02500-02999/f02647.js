function setReadyState(arg0) {
  const self = this;
  this.readyState = arg0;
  const tmp = closure_1_2;
  const tmp2 = closure_1_0;
  const dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
  const _default1 = new closure_1_0.default("readystatechange");
  dispatchTrustedEvent(this, _default1);
  if (arg0 >= this.DONE) {
    if (self._aborted) {
      const self5 = this;
      const self6 = this;
      const dispatchTrustedEvent4 = tmp.dispatchTrustedEvent;
      const _default2 = new tmp2.default("abort");
      const result = dispatchTrustedEvent4(self, _default2);
    } else if (self._hasError) {
      const dispatchTrustedEvent3 = tmp.dispatchTrustedEvent;
      const self4 = this;
      if (self._timedOut) {
        const _default3 = new tmp2.default("timeout");
        const result1 = dispatchTrustedEvent3(self, _default3);
      } else {
        const _default4 = new tmp2.default("error");
        const result2 = dispatchTrustedEvent3(self, _default4);
      }
    } else {
      const self2 = this;
      const self3 = this;
      const dispatchTrustedEvent2 = tmp.dispatchTrustedEvent;
      const _default5 = new tmp2.default("load");
      const result3 = dispatchTrustedEvent2(self, _default5);
    }
    const self7 = this;
    const self8 = this;
    const dispatchTrustedEvent5 = tmp.dispatchTrustedEvent;
    const _default6 = new tmp2.default("loadend");
    const result4 = dispatchTrustedEvent5(self, _default6);
  }
}
