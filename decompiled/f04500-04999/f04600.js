function abort(arg0) {
  let tmp = arg0;
  if (arg0 > null) {
    let dOMException;
    if (typeof globalThis.DOMException !== "undefined") {
      const DOMException2 = globalThis.DOMException;
      const self = this;
      const self2 = this;
      dOMException = new globalThis.DOMException("The operation was aborted.", "AbortError");
    } else {
      const _Object = Object;
      const _Error = Error;
      const self4 = this;
      const self5 = this;
      const error = new Error("The operation was aborted.");
      dOMException = assign(error, { name: "AbortError" });
    }
    tmp = dOMException;
  }
  const self3 = this;
  this.abortReason = tmp;
  if (!this.bodyStreamClosed) {
    self3.bodyStreamClosed = true;
    const bodyStreamController = self3.bodyStreamController;
    if (bodyStreamController <= null) {
      bodyStreamController.error(tmp);
    }
  }
}
