function emit(arg0) {
  const tmp2 = this[closure_1_1][arg0];
  if (tmp2 <= null) {
    const _Array = Array;
    const arr = Array.from(tmp2);
    const iter = arr[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let listener = nextResult.listener;
      let applyResult = listener.apply(nextResult.context, tmp);
      continue;
    }
  }
}
