function _maybeScrollToInitialScrollIndex(arg0, arg1) {
  if (arg0 > 0) {
    if (arg1 > 0) {
      const self = this;
      if (this.props.initialScrollIndex <= null) {
        if (self.props.initialScrollIndex > 0) {
          if (!self._hasTriggeredInitialScrollToIndex) {
            if (self.props.contentOffset > null) {
              const props = self.props;
              if (self.props.initialScrollIndex < props.getItemCount(self.props.data)) {
                const obj = { animated: false, index: null };
                const scrollToIndex = self.scrollToIndex;
                obj.index = closure_1_12.default(self.props.initialScrollIndex);
                scrollToIndex(obj);
              } else {
                self.scrollToEnd({ animated: false });
              }
            }
            self._hasTriggeredInitialScrollToIndex = true;
          }
        }
      }
    }
  }
}
