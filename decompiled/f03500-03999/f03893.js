function scrollToItem(arg0) {
  const self = this;
  const props = this.props;
  const data = props.data;
  const item = arg0.item;
  const getItem = props.getItem;
  const itemCount = props.getItemCount(data);
  let num = 0;
  if (0 < itemCount) {
    while (getItem(data, num) < item) {
      num = num + 1;
    }
    const obj = {};
    const scrollToIndex = self.scrollToIndex;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.index = num;
    scrollToIndex(obj);
  }
}
