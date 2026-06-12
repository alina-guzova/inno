import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import com.huzova.task_1.collection.CustomLinkedList;
import com.huzova.task_1.collection.impl.CustomLinkedListImpl;
import com.huzova.task_1.exception.EmptyListException;
import com.huzova.task_1.exception.ListIndexOutOfBoundsException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CustomLinkedListImplTest {

  private static final int EXPECTED_FIRST = 153;
  private static final int EXPECTED_SECOND = 204;
  private static final int EXPECTED_THIRD = 380;


  private CustomLinkedList<Integer> list;

  @BeforeEach
  void setUp() {
    list = new CustomLinkedListImpl<>();
  }

  @Nested
  class AddMethods {

    @Test
    void addFirst_ShouldAddElementToTheBeginningWhenListIsEmpty() {
      //when
      list.addFirst(EXPECTED_FIRST);

      //then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_FIRST);
    }

    @Test
    void addFirst_ShouldAddElementToTheBeginningWhenListIsNotEmpty() {
      //given
      list.addFirst(EXPECTED_SECOND);

      //when
      list.addFirst(EXPECTED_FIRST);

      //then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_SECOND);
    }

    @Test
    void addLast_ShouldAddElementToTheEndWhenListIsEmpty() {
      //when
      list.addLast(EXPECTED_FIRST);

      //then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_FIRST);
    }

    @Test
    void addLast_ShouldAddElementToTheEndWhenListIsNotEmpty() {
      // given
      list.addLast(EXPECTED_FIRST);

      // when
      list.addLast(EXPECTED_SECOND);

      // then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_SECOND);
    }

    @Test
    void add_ShouldAddElementByIndexInMiddle() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_THIRD);

      //when
      list.add(1, EXPECTED_SECOND);

      //then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.get(1)).isEqualTo(EXPECTED_SECOND);
      assertThat(list.getLast()).isEqualTo(EXPECTED_THIRD);
    }

    @Test
    void add_ShouldAddElementByIndexInBeginning() {
      //given
      list.addLast(EXPECTED_SECOND);

      //when
      list.add(0, EXPECTED_FIRST);

      //then
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_SECOND);
    }


    @Test
    void add_ShouldThrowExceptionWhenListIsEmpty() {

      assertThatThrownBy(() -> list.add(0, EXPECTED_FIRST)).isInstanceOf(EmptyListException.class);
    }

    @Test
    void add_ShouldThrowExceptionWhenIndexOutOfBounds() {
      //given
      list.addFirst(EXPECTED_FIRST);

      //when & then
      assertThatThrownBy(() -> list.add(-1, EXPECTED_SECOND)).isInstanceOf(ListIndexOutOfBoundsException.class);
      assertThatThrownBy(() -> list.add(1, EXPECTED_SECOND)).isInstanceOf(ListIndexOutOfBoundsException.class);
    }
  }

  @Nested
  class GetMethods {

    @Test
    void getFirst_ShouldReturnFirstElementWhenListIsNotEmpty() {
      //given
      list.addFirst(EXPECTED_FIRST);

      //when
      int actual = list.getFirst();

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
    }

    @Test
    void getFirst_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.getFirst()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void getLast_ShouldReturnLastElementWhenListIsNotEmpty() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);

      //when
      int actual = list.getLast();

      //then
      assertThat(actual).isEqualTo(EXPECTED_SECOND);
    }

    @Test
    void getLast_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.getLast()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void get_ShouldReturnElementByIndex() {
      //given
      list.addFirst(EXPECTED_FIRST);

      //when
      int actual = list.get(0);

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
    }

    @Test
    void get_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.get(1)).isInstanceOf(EmptyListException.class);
    }

    @Test
    void get_ShouldThrowExceptionWhenIndexOutOfBounds() {
      //given
      list.addFirst(EXPECTED_FIRST);

      //then
      assertThatThrownBy(() -> list.get(-1)).isInstanceOf(ListIndexOutOfBoundsException.class);
      assertThatThrownBy(() -> list.get(1)).isInstanceOf(ListIndexOutOfBoundsException.class);
    }
  }

  @Nested
  class RemoveMethods {

    @Test
    void removeFirst_ShouldReturnAndRemoveFirstElement() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.removeFirst();

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getFirst()).isEqualTo(EXPECTED_SECOND);
      assertThat(list.getLast()).isEqualTo(EXPECTED_THIRD);
    }

    @Test
    void removeFirst_ShouldClearListWhenOnlyOneElementExists() {
      //given
      list.addFirst(EXPECTED_FIRST);

      //when
      int actual = list.removeFirst();

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
      assertThatThrownBy(() -> list.getFirst()).isInstanceOf(EmptyListException.class);
      assertThatThrownBy(() -> list.getLast()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void removeFirst_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.removeFirst()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void removeLast_ShouldReturnAndRemoveLastElement() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.removeLast();

      //then
      assertThat(actual).isEqualTo(EXPECTED_THIRD);
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_SECOND);
    }

    @Test
    void removeLast_ShouldClearListWhenOnlyOneElementExists() {
      //given
      list.addLast(EXPECTED_FIRST);

      //when
      int actual = list.removeLast();

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
      assertThatThrownBy(() -> list.getFirst()).isInstanceOf(EmptyListException.class);
      assertThatThrownBy(() -> list.getLast()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void removeLast_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.removeLast()).isInstanceOf(EmptyListException.class);
    }

    @Test
    void remove_ShouldRemoveFirstElementWhenIndexIsZero() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.remove(0);

      //then
      assertThat(actual).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getFirst()).isEqualTo(EXPECTED_SECOND);
      assertThat(list.getLast()).isEqualTo(EXPECTED_THIRD);
    }

    @Test
    void remove_ShouldRemoveLastElementWhenIndexIsLast() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.remove(2);

      //then
      assertThat(actual).isEqualTo(EXPECTED_THIRD);
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_SECOND);
    }

    @Test
    void remove_ShouldRemoveMiddleElement() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.remove(1);

      //then
      assertThat(actual).isEqualTo(EXPECTED_SECOND);
      assertThat(list.getFirst()).isEqualTo(EXPECTED_FIRST);
      assertThat(list.getLast()).isEqualTo(EXPECTED_THIRD);
    }

    @Test
    void remove_ShouldThrowExceptionWhenListIsEmpty() {
      //when & then
      assertThatThrownBy(() -> list.remove(0)).isInstanceOf(EmptyListException.class);
    }

    @Test
    void remove_ShouldThrowExceptionWhenIndexOutOfBounds() {
      //given
      list.addLast(EXPECTED_FIRST);

      //when & then
      assertThatThrownBy(() -> list.remove(1)).isInstanceOf(ListIndexOutOfBoundsException.class);
      assertThatThrownBy(() -> list.remove(-1)).isInstanceOf(ListIndexOutOfBoundsException.class);
    }
  }

  @Nested
  class SizeMethod {

    @Test
    void size_ShouldReturnListSizeWhenListIsNotEmpty() {
      //given
      list.addLast(EXPECTED_FIRST);
      list.addLast(EXPECTED_SECOND);
      list.addLast(EXPECTED_THIRD);

      //when
      int actual = list.size();

      //then
      assertThat(actual).isEqualTo(3);
    }

    @Test
    void size_ShouldReturnZeroWhenListIsEmpty() {
      // when
      int actualSize = list.size();

      // then
      assertThat(actualSize).isZero();
    }
  }
}
