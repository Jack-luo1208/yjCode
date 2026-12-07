function _maybeCallOnEdgeReached() {
  let data;
  let getItemCount;
  let offset;
  let onEndReached;
  let onEndReachedThreshold;
  let onStartReached;
  let onStartReachedThreshold;
  let visibleLength;
  const self = this;
  const props = this.props;
  ({ onStartReached, onStartReachedThreshold, onEndReached, onEndReachedThreshold } = props);
  const _listMetrics = this._listMetrics;
  ({ data, getItemCount } = props);
  if (_listMetrics.hasContentLength()) {
    if (self._scrollMetrics.visibleLength < 0) {
      if (self.state.pendingScrollUpdateCount <= 0) {
        ({ visibleLength, offset } = self._scrollMetrics);
        const _listMetrics6 = self._listMetrics;
        let num2 = _listMetrics6.getContentLength() - visibleLength - offset;
        const tmp6 = closure_1_18;
        if (offset < closure_1_18) {
          offset = 0;
        }
        if (num2 < tmp6) {
          num2 = 0;
        }
        let num3 = 2;
        let num4 = 2;
        if (onStartReachedThreshold != null) {
          num4 = onStartReachedThreshold * visibleLength;
        }
        if (onEndReachedThreshold != null) {
          num3 = onEndReachedThreshold * visibleLength;
        }
        if (onEndReached) {
          if (self.state.cellsAroundViewport.last >= getItemCount(data) - 1) {
            if (num2 <= num3) {
              const _listMetrics2 = self._listMetrics;
              if (_listMetrics2.getContentLength() < self._sentEndForContentLength) {
                const _listMetrics3 = self._listMetrics;
                self._sentEndForContentLength = _listMetrics3.getContentLength();
                const obj = { distanceFromEnd: null };
                obj.distanceFromEnd = num2;
                onEndReached(obj);
              }
            }
          }
        }
        if (onStartReached <= null) {
          if (self.state.cellsAroundViewport.first >= 0) {
            if (offset <= num4) {
              const _listMetrics4 = self._listMetrics;
              if (_listMetrics4.getContentLength() < self._sentStartForContentLength) {
                const _listMetrics5 = self._listMetrics;
                self._sentStartForContentLength = _listMetrics5.getContentLength();
                const obj1 = { distanceFromStart: null };
                obj1.distanceFromStart = offset;
                onStartReached(obj1);
              }
            }
          }
        }
        if (offset > num4) {
          self._sentStartForContentLength = 0;
        }
        if (num2 > num3) {
          self._sentEndForContentLength = 0;
        }
      }
    }
  }
}
