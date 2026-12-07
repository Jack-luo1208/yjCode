function createFromError(arg0) {
  let cause;
  let stack;
  const message = arg0.message;
  const obj = { cause: arg0.cause, stack: arg0.stack };
  const tmp2 = closure_1_1;
  if (typeof closure_1_1 !== "function") {
    const merged = Object.assign();
  }
  ({ cause, stack } = obj);
  const tmp1 = new tmp("fetch failed: " + message, message, tmp2, tmp);
  tmp1.cause = cause;
  tmp1.stack = stack;
  return tmp1;
}
