package de.tum.in.ase.eist;

import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.verify;
import org.easymock.EasyMockExtension;
import org.easymock.Mock;
import org.easymock.TestSubject;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(EasyMockExtension.class)
class DiscussionTest {

    @TestSubject
    private Discussion discussion = new Discussion();

    @Mock
    Course courseMock;
    @Mock
    Comment commentMock;

    // TODO implement the tests
    @Test
    void testComment() {
        int noComments = discussion.getNumberOfComments();
        var expected = noComments + 1;
        expect(commentMock.save()).andReturn(true);
        replay(commentMock);
        discussion.addComment(commentMock);
        assertEquals(discussion.getNumberOfComments(), expected);
        verify(commentMock);
    }

    @Test
    void testCommentIfSavingFails() {
        int expected = discussion.getNumberOfComments();
        expect(commentMock.save()).andReturn(false);
        replay(commentMock);
        discussion.addComment(commentMock);
        assertEquals(discussion.getNumberOfComments(), expected);
        verify(commentMock);
    }

    @Test
    void testStartCourseDiscussion() {
        Person person = new Lecturer("", "", null);
        expect(courseMock.isDiscussionAllowed(person)).andReturn(true);
        replay(courseMock);
        var returnVal = discussion.startCourseDiscussion(courseMock, person, "currentTopic");
        assertTrue(returnVal);
        assertEquals("currentTopic", discussion.getTopic());
        assertEquals(courseMock, discussion.getCourse());
        verify(courseMock);
    }

}
