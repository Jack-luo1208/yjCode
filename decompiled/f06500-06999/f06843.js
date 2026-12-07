function convertRedirect(arg0, arg1) {
  let tmp6;
  let tmp8;
  const obj = {};
  const searchResult = arg0.search(/[?#]/);
  let str = arg0;
  if (searchResult !== -1) {
    str = arg0.slice(0, searchResult);
  }
  let str2 = "";
  if (searchResult !== -1) {
    str2 = arg0.slice(searchResult);
  }
  const parts = str.split("/");
  const found = parts.filter(Boolean);
  const str3 = arg1.source;
  const parts1 = str3.split("/");
  const found1 = parts1.filter(Boolean);
  const entries = found1.entries();
  const iter = entries[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp18 = nextResult;
    [tmp6, tmp8] = nextResult;
    let tmp9 = closure_1_5;
    let tmp10 = tmp7;
    let matchDynamicNameResult = closure_1_5.matchDynamicName(tmp8);
    let tmp12 = matchDynamicNameResult;
    if (tmp12) {
      let tmp13 = matchDynamicNameResult;
      let tmp14 = matchDynamicNameResult;
      let name = tmp12.name;
      if (tmp12.deep) {
        obj[name] = found.slice(tmp5);
        let tmp16 = iter;
        iter.return();
        break;
      } else {
        let tmp15 = tmp5;
        obj[name] = found[tmp6];
        continue;
      }
      let tmp17 = closure_1_11;
      let _HermesInternal = HermesInternal;
      return "/" + closure_1_11(arg1.destination, obj) + str2;
    }
    continue;
  }
}
