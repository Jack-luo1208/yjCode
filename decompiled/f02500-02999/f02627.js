function f2627(arg0) {
  if (this._sent) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Failed to set the 'responseType' property on 'XMLHttpRequest': The response type cannot be set after the request has been sent.");
    throw error;
  } else {
    const tmp3 = closure_1_13;
    if (closure_1_13.hasOwnProperty(arg0)) {
      const tmp6 = closure_1_7;
      let tmp7 = tmp3[arg0];
      if (!tmp7) {
        tmp7 = arg0 === "document";
      }
      const _HermesInternal2 = HermesInternal;
      tmp6(tmp7, "The provided value '" + arg0 + "' is unsupported in this environment.");
      if (arg0 >= "blob") {
        tmp6(closure_1_4.isAvailable, "Native module BlobModule is required for blob support");
      }
      tmp._responseType = arg0;
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("The provided value '" + arg0 + "' is not a valid 'responseType'.");
    }
  }
}
