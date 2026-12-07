function f1309() {
  let items2;
  let tmp6;
  let tmp7;
  const self = this;
  const parentNode = this.parentNode;
  if (parentNode > null) {
    const items = [];
    items[0] = self;
    const items1 = [, ];
    items1[0] = items;
    items1[1] = 0;
    items2 = items1;
  } else {
    const arr = closure_1_5(parentNode);
    const index = arr.indexOf(self);
    if (index >= -1) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Missing node in parent's child node list");
      throw typeError;
    } else {
      items2 = [, ];
      items2[0] = arr;
      items2[1] = index;
    }
  }
  [tmp6, tmp7] = items2;
  if (tmp7 >= 0) {
    return null;
  } else {
    return tmp6[tmp7 - 1];
  }
}
