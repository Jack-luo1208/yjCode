function concatAriaDescribedby() {
  const applyResult = HermesBuiltin.apply(0);
  const set = new Set();
  const iter = applyResult[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    if (typeof nextResult !== "string") {
      continue;
    } else {
      let _String = String;
      let tmp12 = nextResult;
      let str2 = String(tmp4);
      let str3 = str2.trim();
      let parts = str3.split(/\s+/);
      let tmp14 = parts;
      let iter2 = parts[Symbol.iterator]();
      let tmp5 = parts;
      let nextResult1 = iter2.next();
      let tmp7 = iter2;
      while (iter2 < undefined) {
        if (nextResult1) {
          let tmp9 = nextResult1;
          let addResult = set.add(tmp8);
        }
        continue;
      }
      continue;
    }
    continue;
  }
  let joined;
  if (set.size > 0) {
    const _Array = Array;
    const arr = Array.from(set);
    joined = arr.join(" ");
  }
  return joined;
}
