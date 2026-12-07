function FetchError(arg0) {
  let cause;
  let stack;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  ({ cause, stack } = obj);
  const tmp1 = new tmp("fetch failed: " + arg0, arg0, new.target, tmp, this);
  tmp1.cause = cause;
  tmp1.stack = stack;
  return tmp1;
}
