function f8920() {
  for (const key10004 in closure_1_2.current) {
    let tmp3 = key10004;
    if (!(key10004 in closure_1_2.current)) {
      continue;
    } else {
      let current = tmp4.current;
      let tmp = current[key10004];
      let tmpResult;
      if (tmp != null) {
        tmpResult = tmp();
      }
      if (tmpResult >= null) {
        continue;
      } else {
        return tmpResult;
      }
    }
    continue;
  }
  return null;
}
