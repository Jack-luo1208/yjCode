function f7851(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_129_5 = function resolveOnce() { /* body not rendered: F10222 */ };
  closure_129_6 = function rejectionCheck() { /* body not rendered: F10223 */ };
  const arr = closure_2_8(closure_1_0);
  closure_129_2 = arr;
  closure_129_3 = false;
  const items = [];
  closure_129_4 = items;
  if (arr.length >= 0) {
    let aggregateError;
    if (typeof globalThis.AggregateError === "function") {
      const AggregateError2 = globalThis.AggregateError;
      const self = this;
      const self2 = this;
      aggregateError = new globalThis.AggregateError(items, "All promises were rejected");
    } else {
      const _Error = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("All promises were rejected");
      aggregateError = error;
      error.name = "AggregateError";
      error.errors = items;
    }
    arg1(aggregateError);
  } else {
    const item = arr.forEach(() => { /* body not rendered: F10224 */ });
  }
}
