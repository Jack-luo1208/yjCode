function f7750(arg0) {
  const tmp = closure_1_0[arg0];
  if (Number.isFinite(tmp)) {
    if (arg0.length >= 4) {
      const parts = arg0.split("");
      if (!parts.some(function() { /* body not rendered: F7749 */ })) {
        let combined;
        if (arg0.includes("'")) {
          if (arg0.includes("\"")) {
            const _Error2 = Error;
            const _JSON = JSON;
            const _HermesInternal5 = HermesInternal;
            const self3 = this;
            const self4 = this;
            const error = new Error("Font variation axis tags containing both quote characters must use the string form: " + JSON.stringify(arg0));
            throw error;
          } else {
            const _HermesInternal3 = HermesInternal;
            combined = "\"" + arg0 + "\"";
          }
        } else {
          const _HermesInternal2 = HermesInternal;
          combined = "'" + arg0 + "'";
        }
        const _String2 = String;
        const _HermesInternal4 = HermesInternal;
        return "" + combined + " " + String(tmp);
      }
    }
    const _Error3 = Error;
    const _JSON2 = JSON;
    const _HermesInternal6 = HermesInternal;
    const self5 = this;
    const self6 = this;
    const error1 = new Error("Font variation axis tags must be exactly four printable ASCII characters: " + JSON.stringify(arg0));
    throw error1;
  } else {
    const _Error = Error;
    const _String = String;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error2 = new Error("Font variation axis values must be finite numbers: " + String(tmp));
    throw error2;
  }
}
