function listenerCount(arg0) {
  const tmp = this[closure_1_1][arg0];
  let num = 0;
  if (tmp != null) {
    num = tmp.size;
  }
  return num;
}
