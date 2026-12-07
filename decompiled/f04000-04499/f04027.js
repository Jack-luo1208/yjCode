function _getSeparatorComponent(arg0, arg1, arg2) {
  const self = this;
  const tmp = arg1 || self._subExtractor(arg0);
  if (tmp) {
    const SectionSeparatorComponent = self.props.SectionSeparatorComponent;
    const props = self.props;
    const diff = arg2 - 1;
    const tmp6 = tmp.index === props.getItemCount(tmp.section.data) - 1;
    if (SectionSeparatorComponent) {
      if (tmp6) {
        return SectionSeparatorComponent;
      }
    }
    if (tmp.section.ItemSeparatorComponent || self.props.ItemSeparatorComponent) {
      if (!tmp6) {
        if (arg0 < diff) {
          return tmp.section.ItemSeparatorComponent || self.props.ItemSeparatorComponent;
        }
      }
    }
    return null;
  } else {
    return null;
  }
}
