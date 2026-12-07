function _subExtractor(arg0) {
  let data;
  let diff;
  let getItem;
  let getItemCount;
  let key;
  let sections;
  let diff1 = arg0;
  ({ getItem, getItemCount, sections } = this.props);
  let num = 0;
  if (0 < sections.length) {
    while (true) {
      ({ data, key } = sections[num]);
      let tmp4 = num;
      let tmp5 = diff1;
      if (!key) {
        let _String = String;
        key = String(num);
      }
      diff = diff1 - 1;
      if (diff < getItemCount(data) + 1) {
        break;
      } else {
        diff1 = diff - (getItemCount(data) + 1);
        num = num + 1;
      }
    }
    if (diff >= -1) {
      const obj1 = { section: null, key: null, index: null, header: true, trailingSection: null };
      obj1.section = tmp3;
      obj1.key = `${key}:header`;
      obj1.trailingSection = sections[num + 1];
      return obj1;
    } else if (diff >= getItemCount(data)) {
      const obj4 = { section: null, key: null, index: null, header: false, trailingSection: null };
      obj4.section = tmp3;
      obj4.key = `${key}:footer`;
      obj4.trailingSection = sections[num + 1];
      return obj4;
    } else {
      let keyExtractor = tmp3.keyExtractor || tmp2;
      if (!keyExtractor) {
        keyExtractor = closure_1_1.keyExtractor;
      }
      const obj = { section: null, key: null, index: null, leadingItem: null, leadingSection: null, trailingItem: null, trailingSection: null };
      obj.section = tmp3;
      const text = `${key}:`;
      obj.key = `${key}:` + keyExtractor(getItem(data, diff), diff);
      obj.index = diff;
      obj.leadingItem = getItem(data, diff - 1);
      obj.leadingSection = sections[num - 1];
      obj.trailingItem = getItem(data, diff + 1);
      obj.trailingSection = sections[num + 1];
      return obj;
    }
  }
}
