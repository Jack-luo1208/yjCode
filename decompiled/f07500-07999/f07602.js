function be(arg0) {
  let iterator;
  let nextMethod;
  try {
    ({ nextMethod, iterator } = arg0);
  } catch (e) {
    if (typeof nextMethod !== "function") {
      const _TypeError2 = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError = new TypeError("Argument is not a function");
      throw typeError;
    } else {
      let applyResult;
      const items = [];
      const _Function = Function;
      const call = apply.call;
      if (tmp == call) {
        applyResult = apply(iterator, items);
      } else {
        applyResult = call(nextMethod, iterator, items);
      }
      let tmp4 = typeof applyResult === "object";
      if (tmp4) {
        tmp4 = null !== applyResult;
      }
      if (!tmp4) {
        tmp4 = typeof applyResult === "function";
      }
      if (tmp4) {
        return applyResult;
      } else {
        const _TypeError = TypeError;
        const self = this;
        const self2 = this;
        const typeError1 = new TypeError("The iterator.next() method must return an object");
        throw typeError1;
      }
    }
  }
}
