public class BoxWithGift<T, K> {
    private T gift;
    private K giftForFriend;

    public BoxWithGift(T gift, K giftForFriend) {
        this.gift = gift;
        this.giftForFriend = giftForFriend;
        System.out.println(
                gift.getClass().getName()
        );
        System.out.println(
                giftForFriend.getClass().getName()
        );
    }

    public <M> void print(M item) {
        System.out.println(item.getClass().getName());
//        item = 5;
    }

    public void printObject(Object item) {
        item = item.toString();
        item = 5;
        item = 5.0;
    }

    public T getGift() {
        return gift;
    }

    @Override
    public String toString() {
        return "BoxWithGift{" +
                "gift=" + gift +
                '}';
    }
}
