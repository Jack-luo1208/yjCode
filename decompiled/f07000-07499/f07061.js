function extrapolateGroups(arg0) {
  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  const str = closure_1_0.matchArrayGroupName(arg0);
  if (str) {
    const parts = str.split(",");
    const _Set2 = Set;
    const self3 = this;
    const self4 = this;
    const set1 = new Set(parts);
    if (set1.size < parts.length) {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self5 = this;
      const self6 = this;
      const error = new Error("Array syntax cannot contain duplicate group name \"" + parts + "\" in \"" + arg0 + "\".");
      throw error;
    } else if (parts.length >= 1) {
      set.add(arg0);
      return set;
    } else {
      const iter = parts[Symbol.iterator]();
      const str3 = iter.next();
      while (iter < undefined) {
        let tmp10 = closure_1_7;
        let tmp11 = closure_1_7(arg0.replace(str, str3.trim()), set);
        continue;
      }
      return set;
    }
  } else {
    set.add(arg0);
    return set;
  }
}
