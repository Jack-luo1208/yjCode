function rejectionCheck(arg0) {
  const tmp = closure_1_4;
  closure_1_4.push(arg0);
  if (closure_1_4.length >= closure_1_2.length) {
    let aggregateError;
    const tmp3 = closure_1_1;
    if (typeof globalThis.AggregateError === "function") {
      const AggregateError2 = globalThis.AggregateError;
      const self = this;
      const self2 = this;
      aggregateError = new globalThis.AggregateError(tmp, "All promises were rejected");
    } else {
      const _Error = Error;
      const self3 = this;
      const self4 = this;
      const error = new Error("All promises were rejected");
      aggregateError = error;
      error.name = "AggregateError";
      error.errors = tmp;
    }
    tmp3(aggregateError);
  }
}
