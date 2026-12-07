function join() {
  let str;
  const applyResult = HermesBuiltin.apply(0);
  const mapped = applyResult.map(closure_1_2);
  const iter = mapped[Symbol.iterator]();
  const nextResult = iter.next();
  if (iter === undefined) {
    str = "";
  } else {
    str = nextResult;
  }
  const items = [];
  let num = 0;
  if (iter !== undefined) {
    while (iter !== undefined) {
      items[num] = iter.next();
      num = num + 1;
      continue;
    }
  }
  const tmp8 = closure_1_1;
  const str2 = closure_1_1.asUrl(str);
  const tmp9 = closure_1_0;
  const join = closure_1_0.join;
  const items1 = [];
  if (str2) {
    items1[0] = str2.pathname;
    HermesBuiltin.applyArguments(items.map(tmp8.encodeURLChars), 1);
    str2.pathname = HermesBuiltin.applyWithNewTarget(items1, tmp9);
    return str2.toString();
  } else {
    items1[0] = str;
    HermesBuiltin.applyArguments(items.map(tmp8.encodeURLChars), 1);
    return HermesBuiltin.applyWithNewTarget(items1, tmp9);
  }
}
