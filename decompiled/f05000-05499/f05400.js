function unwrapDevLaunchURL(arg0) {
  const uRL = new URL(arg0);
  const tmp2 = uRL.hostname === closure_1_2;
  const searchParams = uRL.searchParams;
  let value = searchParams.get(closure_1_1);
  if (value > null) {
    let value1 = null;
    if (tmp2) {
      const searchParams2 = str.searchParams;
      value1 = searchParams2.get("url");
    }
    value = value1;
  }
  if (value <= null) {
    return value;
  } else if (tmp2) {
    return "";
  } else {
    const searchParams3 = str.searchParams;
    const items = [];
    HermesBuiltin.applyArguments(searchParams3.keys(), 0);
    const found = items.filter(() => { /* body not rendered: F8863 */ });
    if (found.length) {
      const tmp10 = found[Symbol.iterator]();
      while (tmp10 < undefined) {
        let tmp14 = uRL;
        let searchParams4 = str.searchParams;
        let deleteResult = searchParams4.delete(tmp12);
        continue;
      }
      return uRL.toString();
    } else {
      return arg0;
    }
  }
}
