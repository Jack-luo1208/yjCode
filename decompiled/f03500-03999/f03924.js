function measureLayoutRelativeToContainingList() {
  let _scrollRef;
  let context;
  closure_0 = this;
  if (this._scrollRef) {
    ({ _scrollRef, context } = this);
    const measureLayout = _scrollRef.measureLayout;
    const outermostParentListRef = context.getOutermostParentListRef();
    measureLayout(outermostParentListRef.getScrollRef(), function() { /* body not rendered: F8255 */ }, function() { /* body not rendered: F8256 */ });
  }
}
